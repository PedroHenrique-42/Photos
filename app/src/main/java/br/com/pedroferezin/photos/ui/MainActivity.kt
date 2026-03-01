package br.com.pedroferezin.photos.ui

import android.graphics.Bitmap
import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ImageView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import br.com.pedroferezin.photos.R
import br.com.pedroferezin.photos.adapter.PhotosAdapter
import br.com.pedroferezin.photos.databinding.ActivityMainBinding
import br.com.pedroferezin.photos.model.PhotosAPI
import br.com.pedroferezin.photos.model.PhotosList
import com.android.volley.Response
import com.android.volley.toolbox.ImageRequest

class MainActivity : AppCompatActivity() {
    private val amb: ActivityMainBinding by lazy {
        ActivityMainBinding.inflate(layoutInflater)
    }

    private val photosList: PhotosList = PhotosList()
    private val photosAdapter: PhotosAdapter by lazy {
        PhotosAdapter(this, photosList)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(amb.root)

        setSupportActionBar(amb.mainTb.apply {
            title = getString(R.string.app_name)
        })

        amb.photosSp.apply {
            adapter = photosAdapter
            onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
                override fun onItemSelected(
                    parent: AdapterView<*>?,
                    view: View?,
                    position: Int,
                    id: Long
                ) {
                    amb.principalImageView.setImageBitmap(null)
                    amb.thumbnailImageView.setImageBitmap(null)

                    val photo = photosList[position]
                    val fixedImageUrl = "${photo.url.replace("via.placeholder.com", "placehold.co")}/FFF.png"
                    val fixedThumbUrl = "${photo.thumbnailUrl.replace("via.placeholder.com","placehold.co")}/FFF.png"

                    retrieveImage(fixedImageUrl, {response ->
                        amb.principalImageView.setImageBitmap(response)
                    })

                    retrieveImage(fixedThumbUrl, {response ->
                        amb.thumbnailImageView.setImageBitmap(response)
                    })
                }


                override fun onNothingSelected(p0: AdapterView<*>?) {}
            }
        }

        retrievePhotos()
    }

    private fun retrievePhotos() =
        PhotosAPI.ProductListRequest(
            { photosList ->
                photosAdapter.addAll(photosList)
            },
            {
                Toast.makeText(this, getString(R.string.request_problem), Toast.LENGTH_SHORT).show()
            }
        ).also { PhotosAPI.getInstance(this).addToRequestQueue(it) }

    private fun retrieveImage(
        imageUrl: String,
        responseListener: Response.Listener<Bitmap>,
    ) = ImageRequest(
        imageUrl,
        responseListener,
        0,
        0,
        ImageView.ScaleType.CENTER,
        Bitmap.Config.ARGB_8888,
        {
            Toast.makeText(this, getString(R.string.request_problem), Toast.LENGTH_SHORT)
                .show()
        }
    ).also {
        PhotosAPI.getInstance(this).addToRequestQueue(it)
    }
}
