package com.example.a8137769assignment2.ui.details

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.navArgs
import com.example.a8137769assignment2.databinding.FragmentDetailsBinding
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class DetailsFragment : Fragment() {

    private var _binding: FragmentDetailsBinding? = null
    private val binding get() = _binding!!

    private val args: DetailsFragmentArgs by navArgs()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentDetailsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val entity = args.selectedEntity

        // Bind data to the views that exist in the new layout
        binding.tvDetailName.text = entity.name
        binding.tvDetailArchitect.text = entity.architect
        binding.tvDetailLocation.text = entity.location
        binding.tvDetailYear.text = entity.yearCompleted.toString()
        binding.tvDetailDescription.text = entity.description
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

