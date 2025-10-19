package com.example.gestaonapalmadaamao.ui.product

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.gestaonapalmadaamao.R
import com.example.gestaonapalmadaamao.data.model.Product
import com.example.gestaonapalmadaamao.databinding.FragmentProductBinding

class ProductFragment : Fragment() {

    private var _binding: FragmentProductBinding? = null
    private val binding get() = _binding!!
    
    private lateinit var productViewModel: ProductViewModel

    
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentProductBinding.inflate(inflater, container, false)
        productViewModel = ViewModelProvider(this).get(ProductViewModel::class.java)

        binding.fabAddProduct.setOnClickListener {
            showAddProductDialog()
        }

        return binding.root
    }

    private fun showAddProductDialog() {
        val builder = AlertDialog.Builder(requireContext())
        val inflater = layoutInflater
        val dialogLayout = inflater.inflate(R.layout.dialog_add_product, null)
        val productName = dialogLayout.findViewById<EditText>(R.id.et_product_name)
        val productPrice = dialogLayout.findViewById<EditText>(R.id.et_product_price)
        val productQuantity = dialogLayout.findViewById<EditText>(R.id.et_product_quantity)

        with(builder) {
            setTitle("Novo Produto")
            setPositiveButton("Salvar") { dialog, which ->
                val name = productName.text.toString()
                val price = productPrice.text.toString().toDoubleOrNull() ?: 0.0
                val quantity = productQuantity.text.toString().toIntOrNull() ?: 0

                if (name.isNotEmpty()) {
                    val newProduct = Product(name = name, price = price, stockQuantity = quantity)
                    productViewModel.insertProduct(newProduct)
                }
            }
            setNegativeButton("Cancelar") { dialog, which ->
            }
            setView(dialogLayout)
            show()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}