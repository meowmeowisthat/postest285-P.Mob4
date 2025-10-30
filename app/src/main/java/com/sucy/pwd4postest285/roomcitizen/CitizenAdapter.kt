package com.sucy.pwd4postest285.roomcitizen


import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.sucy.pwd4postest285.R


class CitizenAdapter : RecyclerView.Adapter<CitizenAdapter.VH>() {
    private var list = listOf<Citizen>()


    fun submitList(newList: List<Citizen>) {
        list = newList
        notifyDataSetChanged()
    }


    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val v = LayoutInflater.from(parent.context).inflate(R.layout.item_citizen, parent, false)
        return VH(v)
    }


    override fun onBindViewHolder(holder: VH, position: Int) {
        val citizen = list[position]
        holder.tvIndex.text = "${position + 1}. ${citizen.name}"
        val detail = "NIK: ${citizen.nik} | ${citizen.kabupaten}, ${citizen.kecamatan}, ${citizen.desa} RT/RW: ${citizen.rt}/${citizen.rw} | ${citizen.gender} | ${citizen.status}"
        holder.tvContent.text = detail
    }


    override fun getItemCount(): Int = list.size


    class VH(view: View) : RecyclerView.ViewHolder(view) {
        val tvIndex: TextView = view.findViewById(R.id.tvIndex)
        val tvContent: TextView = view.findViewById(R.id.tvContent)
    }
}