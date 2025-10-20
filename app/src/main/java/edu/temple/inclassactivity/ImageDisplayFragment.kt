package edu.temple.inclassactivity

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import androidx.lifecycle.ViewModelProvider

const val OG_IMAGE_KEY = "originalImageKey"

class ImageDisplayFragment : Fragment() {

//    private val CURRENT_IMAGE_KEY = "currentImage"
//    private var currentImageId = 0

    private lateinit var imageView: ImageView

    private lateinit var imageViewModel: ImageViewModel

    // set up state of Fragment (assign the properties being stored)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // ** NOTE: Remember to scope the ViewModel on the SAME component/activity!! --> requireActivity()
        imageViewModel = ViewModelProvider(requireActivity())[ImageViewModel::class.java]

//        if (savedInstanceState == null) {
//            arguments?.getInt(OG_IMAGE_KEY)?.run {
//                currentImageId = this
//            }
//        } else {
//            currentImageId = savedInstanceState.getInt(OG_IMAGE_KEY)
//        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_image, container, false).apply {
            imageView = findViewById(R.id.imageView)
        }
    }

    // this callback function ONLY invokes AFTER layout is inflated & fragment is attached
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

//        savedInstanceState?.run {
//            currentImageId = getInt(CURRENT_IMAGE_KEY, 0)
//            if (currentImageId == 0) changeImage(currentImageId)
//        }

//        changeImage(currentImageId)

        // Observes LiveData in ImageViewModel to see if selected image ever changes
        imageViewModel.getSelectedImage().observe(requireActivity()) {
            changeImage(it)
        }

    }

//    override fun onSaveInstanceState(outState: Bundle) {
//        super.onSaveInstanceState(outState)
//        outState.putInt(CURRENT_IMAGE_KEY, currentImageId)
//    }


    fun changeImage(imageId: Int) {
        imageView.setImageResource(imageId)
    }


//    companion object {
//        fun newInstance(image: Int)  = ImageDisplayFragment().apply {
//            arguments = Bundle().apply {
//                putInt(OG_IMAGE_KEY, image)
//            }
//        }
//    }

}