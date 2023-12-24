package uz.smd.marketplatform.ui

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.core.view.isGone
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.Observer
import dagger.hilt.android.AndroidEntryPoint
import uz.smd.marketplatform.R
import uz.smd.marketplatform.databinding.ActivityMainBinding
import uz.smd.marketplatform.ui.catalogs.CatalogsFragment
import uz.smd.marketplatform.ui.main.MainFragment
import uz.smd.marketplatform.ui.profile.ProfileFragment
import uz.smd.marketplatform.ui.trash.TrashFragment


@AndroidEntryPoint
class MainActivity : AppCompatActivity() {
    companion object {
        val handleLoad = MutableLiveData<Boolean>()
        val handleError = MutableLiveData<String>()
        var isMapLoaded=false
        var isAccepted=MutableLiveData<Boolean>(false)
    }
    lateinit var binding: ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        handleBottomClick()
        handleLiveData()
    }

    fun handleLiveData() {
        handleLoad.observe(this, Observer {
            binding.progressBarMain.isGone = !it
        })
        handleError.observe(this, Observer {
            Toast.makeText(this, it, Toast.LENGTH_SHORT).show()
        })
    }

    fun handleBottomClick() {
        binding.lvBottomMenu.btnBottom1.bottomSelelected()
        supportFragmentManager.beginTransaction().replace(R.id.mainContainer, MainFragment())
            .commit()

        binding.lvBottomMenu.btnBottom1.setOnClickListener {
            supportFragmentManager.beginTransaction().replace(R.id.mainContainer, MainFragment())
                .commit()
            it.bottomSelelected()
        }
        binding.lvBottomMenu.btnBottom2.setOnClickListener {
            supportFragmentManager.beginTransaction().replace(R.id.mainContainer, CatalogsFragment())
                .commit()
            it.bottomSelelected()

        }
        binding.lvBottomMenu.btnBottom3.setOnClickListener {
            supportFragmentManager.beginTransaction().replace(R.id.mainContainer, TrashFragment())
                .commit()
            it.bottomSelelected()
        }
        binding.lvBottomMenu.btnBottom4.setOnClickListener {
            supportFragmentManager.beginTransaction().replace(R.id.mainContainer, ProfileFragment())
                .commit()
            it.bottomSelelected()
        }

    }
    fun bottomSelected(view: View){
        view.bottomSelelected()

    }
    fun View.bottomSelelected(){
        binding.lvBottomMenu.btnBottom1.isSelected = false
        binding.lvBottomMenu.btnBottom2.isSelected = false
        binding.lvBottomMenu.btnBottom3.isSelected = false
        binding.lvBottomMenu.btnBottom4.isSelected = false
        binding.lvBottomMenu.btnBottom1.isClickable = true
        binding.lvBottomMenu.btnBottom2.isClickable = true
        binding.lvBottomMenu.btnBottom3.isClickable = true
        binding.lvBottomMenu.btnBottom4.isClickable = true
        this.isSelected=true
        this.isClickable=false

    }
}