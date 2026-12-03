package com.example.a126lttd02_act88_2415053122234

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class VatTuAdapter (
    private val dsVatTu: List<VatTu>,
private val onItemClick: (String) -> Unit
    ): RecyclerView.Adapter<VatTuAdapter.VatTuViewHolder>(){
    class VatTuViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView){
        val txtThongTinChinh: TextView = itemView.findViewById(R.id.txtThongtinChinh)
        val txtThongTinPhu: TextView = itemView.findViewById(R.id.txtThongTinPhu)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): VatTuViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_vat_tu, parent,false)
        return VatTuViewHolder(view)


    }
    }