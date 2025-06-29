package com.rocha.gustavo.algorithms.graph

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.rocha.gustavo.algorithms.graph.databinding.FragmentMainGraphBinding

class MainGraphFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        super.onCreateView(inflater, container, savedInstanceState)
        return FragmentMainGraphBinding.inflate(layoutInflater).root
    }
}