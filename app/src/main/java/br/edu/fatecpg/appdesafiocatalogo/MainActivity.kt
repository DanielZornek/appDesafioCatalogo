package br.edu.fatecpg.appdesafiocatalogo

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import br.edu.fatecpg.appdesafiocatalogo.model.Card
import br.edu.fatecpg.appdesafiocatalogo.model.CardDao
import br.edu.fatecpg.appdesafiocatalogo.model.CardDaoImplement

class MainActivity : AppCompatActivity(R.layout.activity_main) {
    private val dao = CardDaoImplement()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val edt_nome = findViewById<EditText>(R.id.edt_nome)
        val edt_valor = findViewById<EditText>(R.id.edt_valor)
        val edt_image = findViewById<EditText>(R.id.edt_url_image)
        val btn_cadastrar = findViewById<Button>(R.id.btn_cadastrar)
        val btn_ver_lista = findViewById<Button>(R.id.btn_verlista)

        btn_cadastrar.setOnClickListener(){
            val nome = edt_nome.text.toString()
            val valor = edt_valor.text.toString()
            val url_imagem = edt_image.text.toString()

            val novoCard =Card(nome, valor, url_imagem)
            dao.adicionarCard(novoCard)

            val builder = AlertDialog.Builder(this)
            builder.setTitle("Sucesso")
            builder.setMessage("Item Cadastrado")
            val alert = builder.create()
            alert.show()

            edt_valor.text.clear()
            edt_nome.text.clear()
            edt_image.text.clear()
        }

        btn_ver_lista.setOnClickListener(){
            val intent = Intent(this, exibirLista::class.java)

            startActivity(intent)
        }

    }
}