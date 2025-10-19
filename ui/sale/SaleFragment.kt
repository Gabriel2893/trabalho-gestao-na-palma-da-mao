package com.example.gestaonapalmadaamao.ui.sale

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.gestaonapalmadaamao.data.model.Product
import com.example.gestaonapalmadaamao.databinding.FragmentSaleBinding
import com.example.gestaonapalmadaamao.ui.adapter.ProductSaleAdapter

class SaleFragment : Fragment() {

    private var _binding: FragmentSaleBinding? = null
    private val binding get() = _binding!!

    private lateinit var saleViewModel: SaleViewModel
    private val adapter: ProductSaleAdapter by lazy {
        ProductSaleAdapter { product, quantity ->
            updateTotal()
        }
    }
    
    // Mapa para guardar o preço de cada produto para cálculo rápido
    private val productPriceMap = mutableMapOf<Int, Double>()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentSaleBinding.inflate(inflater, container, false)
        saleViewModel = ViewModelProvider(this).get(SaleViewModel::class.java)

        setupRecyclerView()

        saleViewModel.allProducts.observe(viewLifecycleOwner) { products ->
            adapter.setData(products)
            // Preenche o mapa de preços para uso posterior
            products.forEach { productPriceMap[it.id] = it.price }
        }

        binding.btnFinalizeSale.setOnClickListener {
            finalizeSale()
        }

        return binding.root
    }

    private fun setupRecyclerView() {
        binding.recyclerViewProducts.adapter = adapter
        binding.recyclerViewProducts.layoutManager = LinearLayoutManager(requireContext())
    }
    
    private fun updateTotal() {
        val itemsToCalculate = adapter.saleQuantities
        var total = 0.0
        
        itemsToCalculate.forEach { (productId, quantity) ->
            val price = productPriceMap.getOrDefault(productId, 0.0)
            total += price * quantity
        }
        
        binding.tvTotalPrice.text = String.format("Total a Pagar: R$ %.2f", total)
    }

    private fun finalizeSale() {
        val itemsForSale = adapter.getItemsForSale()
        if (itemsForSale.isEmpty()) {
            Toast.makeText(context, "Nenhum item selecionado para a venda!", Toast.LENGTH_SHORT).show()
            return
        }

        saleViewModel.executeSale(itemsForSale)

        Toast.makeText(context, "Venda realizada com sucesso!", Toast.LENGTH_LONG).show()
        
        // Limpa o carrinho e atualiza a UI
        adapter.clearSale()
        updateTotal()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}