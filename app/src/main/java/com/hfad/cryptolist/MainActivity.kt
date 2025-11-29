package com.hfad.cryptolist

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.LiveData
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.hfad.cryptolist.domain.CryptoCurrency
import com.hfad.cryptolist.presentation.CryptocurrencyAdapter
import com.hfad.cryptolist.presentation.MainViewModel
import com.hfad.cryptolist.ui.theme.CryptoListTheme
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    private val viewModel: MainViewModel by viewModels()
    private lateinit var adapter: CryptocurrencyAdapter
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        val recycler  =findViewById<RecyclerView>(R.id.crypto_currency_list)
        recycler.layoutManager = LinearLayoutManager(this)

        adapter = CryptocurrencyAdapter(emptyList())
        recycler.adapter = adapter

        observeCryptoCurrency()
    }

    private fun observeCryptoCurrency(){
        lifecycleScope.launch {
            viewModel.cryptoList.collect { list ->
                adapter.updateList(list)
            }
        }
    }

}

