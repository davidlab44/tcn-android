
package com.example.myapplication.ui.cuentacobro

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.myapplication.databinding.ContentCuentaCobroBinding

class ContentCuentaCobroFragment : Fragment() {

    private var _binding: ContentCuentaCobroBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = ContentCuentaCobroBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}


//import androidx.room.Entity
//import androidx.room.PrimaryKey
//
//@Entity(tableName = "cuenta_cobro")
//data class CuentaCobro(
//    @PrimaryKey val id: Int = 1, // Siempre 1 registro
//    val nombre: String,
//    val cedula: String,
//    val empresa: String,
//    val nit: String,
//    val valor: String,
//    val concepto: String
//)
