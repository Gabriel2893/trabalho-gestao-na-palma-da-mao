package com.example.gestaonapalmadaamao.ui.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.gestaonapalmadaamao.R
import com.example.gestaonapalmadaamao.data.model.Product

class ProductSaleAdapter(
    // Callback para notificar o Fragment quando a quantidade de um item muda
    private val onQuantityChanged: (Product, Int) -> Unit
) : RecyclerView.Adapter<ProductSaleAdapter.ProductViewHolder>() {

    private var productList = emptyList<Product>()
    // Mapa para guardar a quantidade de cada produto selecionado (ID do produto -> quantidade)
    val saleQuantities = mutableMapOf<Int, Int>()

    inner class ProductViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val productName: TextView = itemView.findViewById(R.id.tv_product_name)
        val productQuantity: TextView = itemView.findViewById(R.id.tv_quantity)
        val btnIncrease: Button = itemView.findViewById(R.id.btn_increase)
        val btnDecrease: Button = itemView.findViewById(R.id.btn_decrease)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProductViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_product_sale, parent, false)
        return ProductViewHolder(view)
    }

    override fun onBindViewHolder(holder: ProductViewHolder, position: Int) {
        val currentProduct = productList[position]
        holder.productName.text = currentProduct.name

        // Obtém a quantidade atual do mapa ou assume 0 se não estiver lá
        val currentQuantity = saleQuantities.getOrDefault(currentProduct.id, 0)
        holder.productQuantity.text = currentQuantity.toString()

        // Lógica do botão de aumentar quantidade
        holder.btnIncrease.setOnClickListener {
            var quantity = saleQuantities.getOrDefault(currentProduct.id, 0)
            if (quantity < currentProduct.stockQuantity) { // Não pode vender mais do que tem no estoque
                quantity++
                saleQuantities[currentProduct.id] = quantity
                notifyItemChanged(position)
                onQuantityChanged(currentProduct, quantity)
            }
        }

        // Lógica do botão de diminuir quantidade
        holder.btnDecrease.setOnClickListener {
            var quantity = saleQuantities.getOrDefault(currentProduct.id, 0)
            if (quantity > 0) {
                quantity--
                saleQuantities[currentProduct.id] = quantity
                notifyItemChanged(position)
                onQuantityChanged(currentProduct, quantity)
            }
        }
    }

    override fun getItemCount() = productList.size

    fun setData(products: List<Product>) {
        this.productList = products
        notifyDataSetChanged()
    }

    fun getItemsForSale(): Map<Int, Int> {
        // Retorna apenas os itens com quantidade maior que zero
        return saleQuantities.filter { it.value > 0 }
    }
    
    fun clearSale() {
        saleQuantities.clear()
        notifyDataSetChanged()
    }
}