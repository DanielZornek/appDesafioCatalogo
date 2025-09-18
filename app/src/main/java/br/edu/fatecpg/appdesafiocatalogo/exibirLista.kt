package br.edu.fatecpg.appdesafiocatalogo

import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import br.edu.fatecpg.appdesafiocatalogo.adapter.catalogoAdapter
import br.edu.fatecpg.appdesafiocatalogo.model.CardDaoImplement
import com.google.android.material.floatingactionbutton.FloatingActionButton

class exibirLista : AppCompatActivity(R.layout.activity_exibir_lista) {
    private val dao = CardDaoImplement()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val rvCards = findViewById<RecyclerView>(R.id.rv_cards)
        val cards = dao.obterCard()
        val fab_voltar = findViewById<FloatingActionButton>(R.id.fab_voltar)
        val btn_excluir = findViewById<Button>(R.id.btn_excluir)

        rvCards.layoutManager = LinearLayoutManager(this)
        rvCards.adapter = catalogoAdapter(cards)

        fab_voltar.setOnClickListener(){
            finish()
        }
    }
}