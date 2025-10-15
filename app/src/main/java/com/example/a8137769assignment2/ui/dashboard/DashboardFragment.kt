package com.example.a8137769assignment2.ui.dashboard

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.a8137769assignment2.databinding.FragmentDashboardBinding
import com.example.a8137769assignment2.util.Resource
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class DashboardFragment : Fragment() {

    private var _binding: FragmentDashboardBinding? = null
    private val binding get() = _binding!!

    private val viewModel: DashboardViewModel by viewModels()
    private lateinit var dashboardAdapter: DashboardAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentDashboardBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupRecyclerView()
        observeDashboardState()
        viewModel.fetchDashboardData()
    }

    private fun setupRecyclerView() {
        dashboardAdapter = DashboardAdapter()
        binding.recyclerView.apply {
            adapter = dashboardAdapter
            layoutManager = LinearLayoutManager(context)
        }
    }

    private fun observeDashboardState() {
        lifecycleScope.launch {
            viewModel.dashboardState.collect { state ->
                // THIS IS THE FIX: Use the null-safe 'binding' object to access the ProgressBar.
                binding.progressBar.isVisible = state is Resource.Loading

                when (state) {
                    is Resource.Success -> {
                        dashboardAdapter.submitList(state.data)
                    }
                    is Resource.Error -> {
                        Toast.makeText(context, state.message, Toast.LENGTH_LONG).show()
                    }
                    else -> Unit // Handles Idle state without action
                }
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

