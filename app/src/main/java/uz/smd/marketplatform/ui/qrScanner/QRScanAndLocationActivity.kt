package uz.smd.marketplatform.ui.qrScanner

import android.Manifest
import android.content.pm.PackageManager
import android.location.Location
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationServices
import com.google.android.gms.maps.model.LatLng
import com.journeyapps.barcodescanner.DecoratedBarcodeView
import uz.smd.marketplatform.R

class QRScanAndLocationActivity : AppCompatActivity() {

    private lateinit var barcodeView: DecoratedBarcodeView
    private lateinit var fusedLocationClient: FusedLocationProviderClient
    private var scannedLatLng: LatLng? = null
    private var currentLatLng: LatLng? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_qrscan_location)

        fusedLocationClient = LocationServices.getFusedLocationProviderClient(this)
        barcodeView = findViewById(R.id.barcode_scanner)
        barcodeView.decodeSingle { result ->
            try {
//                val data = result.text.split(",")
//                scannedLatLng = LatLng(data[0].toDouble(), data[1].toDouble())
//                checkLocation()
                if (result.text.equals("Chorvoq Trash can 2025", ignoreCase = true)){
                    showSuccessDialog()
                }
            } catch (e: Exception) {
                Toast.makeText(this, "Invalid QR Code format", Toast.LENGTH_SHORT).show()
                finish()
            }
        }

        checkPermissionsAndStart()
    }


    private fun checkPermissionsAndStart() {
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.CAMERA) != PackageManager.PERMISSION_GRANTED ||
            ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this, arrayOf(
                Manifest.permission.CAMERA,
                Manifest.permission.ACCESS_FINE_LOCATION
            ), 100)
        } else {
            barcodeView.resume()
        }
    }

    private fun checkLocation() {
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED) return

        fusedLocationClient.lastLocation.addOnSuccessListener { location ->
            if (location != null) {
                currentLatLng = LatLng(location.latitude, location.longitude)
                val distance = FloatArray(1)
                Location.distanceBetween(
                    scannedLatLng!!.latitude,
                    scannedLatLng!!.longitude,
                    currentLatLng!!.latitude,
                    currentLatLng!!.longitude,
                    distance
                )
                if (distance[0] <= 1000) {
                    showSuccessDialog()
                } else {
                    Toast.makeText(this, "Too far from scanned location", Toast.LENGTH_LONG).show()
                    finish()
                }
            }
        }
    }

    private fun showSuccessDialog() {
        AlertDialog.Builder(this)
            .setTitle("Tabriklaymiz")
            .setMessage("Sizni tabiatga qushgan xissangiz bilan tabriklaymiz")
            .setCancelable(false)
            .setPositiveButton("OK") { _, _ -> finish() }
            .show()
    }

    override fun onResume() {
        super.onResume()
        barcodeView.resume()
    }

    override fun onPause() {
        super.onPause()
        barcodeView.pause()
    }
}
