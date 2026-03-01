package br.com.pedroferezin.photos.adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.TextView
import br.com.pedroferezin.photos.model.Photo

class PhotosAdapter(
    private val activityContext: Context,
    private val photosList: MutableList<Photo>
) : ArrayAdapter<Photo>(activityContext, android.R.layout.simple_list_item_1, photosList) {
    private data class ProductHolder(val photoTitleTv: TextView)

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val productView = convertView ?: LayoutInflater.from(activityContext)
            .inflate(android.R.layout.simple_list_item_1, parent, false)
            .apply {
                tag = ProductHolder(findViewById(android.R.id.text1))
            }

        (productView.tag as ProductHolder).photoTitleTv.text = photosList[position].title

        return productView
    }
}