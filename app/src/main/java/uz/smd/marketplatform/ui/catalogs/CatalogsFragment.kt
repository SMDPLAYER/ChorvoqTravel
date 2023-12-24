package uz.smd.marketplatform.ui.catalogs

import android.annotation.SuppressLint
import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.Observer
import androidx.recyclerview.widget.RecyclerView
import dagger.hilt.android.AndroidEntryPoint
import uz.smd.marketplatform.R
import uz.smd.marketplatform.ui.main.DetailFragment
import uz.smd.marketplatform.ui.main.DetailItem
import java.util.concurrent.Executors

/**
 * Created by Siddikov Mukhriddin on 2/10/21
 */
val listCatalog= arrayListOf<Catalogs>(
    Catalogs( "Piramida (Chorvoq)", R.drawable.img_san_piramida,"Tabiiy obyektlar"),
    Catalogs( "Piramida (Chorvoq)", R.drawable.img_san_piramida,"Tabiiy obyektlar"),
    Catalogs( "Piramida (Chorvoq)", R.drawable.img_san_piramida,"Tabiiy obyektlar"),
    Catalogs( "Piramida (Chorvoq)", R.drawable.img_san_piramida,"Tabiiy obyektlar"),
)
val listCatalog1= arrayListOf<Catalogs>(
    Catalogs( "Humson buloq", R.drawable.img_san_buloq_humson,"Dam olish maskanlari"),
    Catalogs( "Humson buloq", R.drawable.img_san_buloq_humson,"Dam olish maskanlari"),
)
val listCatalog2= arrayListOf<Catalogs>(
    Catalogs( "Oqtosh Sanataroyasi", R.drawable.img_san_oqtosh,"Tabiiy obyektlar"),
    Catalogs( "Oqtosh Sanataroyasi", R.drawable.img_san_oqtosh,"Tabiiy obyektlar"),
    Catalogs( "Oqtosh Sanataroyasi", R.drawable.img_san_oqtosh,"Tabiiy obyektlar"),
)
val listCatalog3= arrayListOf<Catalogs>(
    Catalogs( "O'zmetkombinat", R.drawable.img_san_uzmetcombinat,"Tabiiy obyektlar"),
    Catalogs( "O'zmetkombinat", R.drawable.img_san_uzmetcombinat,"Tabiiy obyektlar"),
    Catalogs( "O'zmetkombinat", R.drawable.img_san_uzmetcombinat,"Tabiiy obyektlar"),
    Catalogs( "O'zmetkombinat", R.drawable.img_san_uzmetcombinat,"Tabiiy obyektlar"),
    Catalogs( "O'zmetkombinat", R.drawable.img_san_uzmetcombinat,"Tabiiy obyektlar"),
)
val listCatalog4= arrayListOf<Catalogs>(
    Catalogs( "Toshkent - Humson sanatoriyas", R.drawable.img_marshrut_5,"Tabiiy obyektlar"),
    Catalogs( "Xo'jakent - Chimyon", R.drawable.img_marshrut_1,"Tabiiy obyektlar"),
    Catalogs( "Toshkent - Urungach ko'li", R.drawable.img_marshrut_2,"Tabiiy obyektlar"),
    Catalogs( "G'azalkent - Nanay sharsharasi", R.drawable.img_marshrut_3,"Tabiiy obyektlar"),
    Catalogs( "Toshkent - Ugom-Chotqol milliy parki", R.drawable.img_marshrut_4,"Tabiiy obyektlar"),

)
@AndroidEntryPoint
class CatalogsFragment : Fragment(R.layout.fragment_category) {
//    private val viewModel: CatalogsViewModel by viewModels()
val adapterUser=CatalogsAdapter()
    val data= MutableLiveData<List<CatalogsList>>()
    init {
        data.postValue(listUserData())
        data.observe(this, Observer {
            adapterUser.setTasksDay(it)
        })
    }
    @SuppressLint("FragmentLiveDataObserve")
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        adapterUser.setListenerGetPos {
            val newItem=  DetailItem(
                name = getString(R.string.text_humson_title),
                location = getString(R.string.text_humson_location),
                locationLat = getString(R.string.text_humson_lat),
                locationLon = getString(R.string.text_humson_lon),
                phone = getString(R.string.text_humson_phone) ,
                detail = getString(R.string.text_humson_detail),
                img = R.drawable.img_san_buloq_humson
            )
            parentFragmentManager.beginTransaction().replace(R.id.mainContainer, DetailFragment().apply {
                    currentItem = newItem

            }).addToBackStack(null)
                .commit()
        }
        view.findViewById<RecyclerView>(R.id.listPrograms).adapter=adapterUser



    }



    fun listUserData(): List<CatalogsList> {

        val listCatalogs = ArrayList<CatalogsList>()
        listCatalogs.add(CatalogsList(listCatalog4,"Ekoturistik Marshrutlar "))
        listCatalogs.add(CatalogsList(listCatalog,"Tabiiy obyektlar"))
        listCatalogs.add(CatalogsList(listCatalog1,"Dam olish maskanlari"))
        listCatalogs.add(CatalogsList(listCatalog2,"Ovqatlanish maskanlari"))
        listCatalogs.add(CatalogsList(listCatalog3,"Tabiatni muhofaza qilinadigan hududlar"))

//        for (i in 0..6){
//            val listUseAreas = ArrayList<Catalogs>()
//            listUseAreas.add(Catalogs( "Tabiiy obyektlar", R.drawable.img_book,"Tabiiy obyektlar"))
//            listUseAreas.add(Catalogs( "Dam olish maskanlari", R.drawable.img_book,"Tabiiy obyektlar"))
//            listUseAreas.add(Catalogs("Ovqatlanish maskanlari", R.drawable.img_book,"Tabiiy obyektlar"))
//            listUseAreas.add(Catalogs("Tabiatni muhofaza qilinadigan hududlar", R.drawable.img_book,"Tabiiy obyektlar"))
//            listCatalogs.add(CatalogsList(listUseAreas,"Tabiiy obyektlar"))
//        }



        return listCatalogs
    }
}