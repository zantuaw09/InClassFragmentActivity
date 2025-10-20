package edu.temple.inclassactivity

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.lifecycle.ViewModelProvider

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Fetch images into IntArray called imageArray
        val typedArray = resources.obtainTypedArray(R.array.image_ids)
        val imageArray = IntArray(typedArray.length()) {typedArray.getResourceId(it, 0)}
        typedArray.recycle()

        // gives direct reference to ImageViewModel
        val imageViewModel = ViewModelProvider(this)[ImageViewModel::class.java]

        // Attach an instance of ImageDisplayFragment using factory method
//        val imageFragment = ImageListFragment.newInstance(imageArray)

        // Update ViewModel with image collection
        val imageFragment = ImageListFragment()
        imageViewModel.setImages(imageArray)

//        val displayFragment = ImageDisplayFragment.newInstance(R.drawable.ccf_original)
        // Automatically assign default start-up image with ViewModel rather than Factory Method
        imageViewModel.setSelectedImage(R.drawable.ccf_caramelapple)
        val displayFragment = ImageDisplayFragment()

        supportFragmentManager
            .beginTransaction()
            .add(R.id.imageFragmentContainer1, imageFragment)
            .add(R.id.displayFragmentContainer2, displayFragment)
            .addToBackStack(null)
            .setReorderingAllowed(false)
            .commit()
    }
}