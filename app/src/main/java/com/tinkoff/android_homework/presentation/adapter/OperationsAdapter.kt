package com.tinkoff.android_homework.presentation.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.tinkoff.android_homework.R
import com.tinkoff.android_homework.presentation.model.operations.OperationItem
import com.tinkoff.android_homework.presentation.model.operations.OperationType
import java.text.DecimalFormat
import java.text.DecimalFormatSymbols
import java.util.Locale

/**
 * Адаптер списка операций.
 * Для каждой операции отображает иконку (слева), описание (по центру) и сумму (справа).
 */
class OperationsAdapter :
    ListAdapter<OperationItem, OperationsAdapter.OperationViewHolder>(OperationDiffCallback) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): OperationViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.operation_recycler_item, parent, false)
        return OperationViewHolder(view)
    }

    override fun onBindViewHolder(holder: OperationViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class OperationViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {

        private val icon: ImageView = itemView.findViewById(R.id.operation_icon)
        private val title: TextView = itemView.findViewById(R.id.operation_title)
        private val sum: TextView = itemView.findViewById(R.id.operation_sum)

        fun bind(item: OperationItem) {
            title.text = item.operationTitle

            val (iconRes, sign) = when (item.operationType) {
                OperationType.INCOME -> R.drawable.income_icon to "+"
                OperationType.OUTCOME -> R.drawable.spending_icon to "-"
            }
            icon.setImageResource(iconRes)
            sum.text = "$sign${formatAmount(item.operationSum)} ₽"
        }

        private fun formatAmount(amount: Int): String = amountFormat.format(amount)
    }

    private companion object {
        // Формат "78 100": разделитель разрядов - пробел
        val amountFormat = DecimalFormat(
            "#,###",
            DecimalFormatSymbols(Locale.getDefault()).apply { groupingSeparator = ' ' }
        )
    }
}

private object OperationDiffCallback : DiffUtil.ItemCallback<OperationItem>() {
    // У операции нет уникального идентификатора, поэтому сравниваем по содержимому.
    override fun areItemsTheSame(oldItem: OperationItem, newItem: OperationItem): Boolean =
        oldItem == newItem

    override fun areContentsTheSame(oldItem: OperationItem, newItem: OperationItem): Boolean =
        oldItem == newItem
}
