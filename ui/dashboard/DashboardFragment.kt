package com.example.gestaonapalmadaamao.ui.dashboard

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import com.example.gestaonapalmadaamao.databinding.FragmentDashboardBinding
import com.github.mikephil.charting.charts.BarChart

class DashboardFragment : Fragment() {

    private var _binding: FragmentDashboardBinding? = null
    private val binding get() = _binding!!
    
    private lateinit var dashboardViewModel: DashboardViewModel

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentDashboardBinding.inflate(inflater, container, false)
        dashboardViewModel = ViewModelProvider(this).get(DashboardViewModel::class.java)

        dashboardViewModel.totalSalesToday.observe(viewLifecycleOwner) { total ->
            binding.tvTotalSalesValue.text = String.format("R$ %.2f", total)
        }
        
        dashboardViewModel.topSellingProduct.observe(viewLifecycleOwner) { productName ->
             binding.tvTopProductValue.text = productName ?: "Nenhuma venda hoje"
        }
        
        return binding.root
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}