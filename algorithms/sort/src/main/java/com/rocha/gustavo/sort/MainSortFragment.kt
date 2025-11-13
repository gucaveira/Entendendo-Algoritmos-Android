package com.rocha.gustavo.sort

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.rocha.gustavo.sort.databinding.FragmentSortMainBinding
import com.rocha.gustavo.sort.view.BubbleSortView
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.launch

@AndroidEntryPoint
class MainSortFragment : Fragment() {
    private lateinit var binding: FragmentSortMainBinding

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        super.onCreateView(inflater, container, savedInstanceState)
        binding = FragmentSortMainBinding.inflate(layoutInflater)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.root.addView(
            BubbleSortView(requireContext())
                .apply {
                    GlobalScope.launch(Dispatchers.Main) {
                        this@apply.run()
                    }
                }
        )
    }
}