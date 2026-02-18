package mx.edu.itson.practica2_216690

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        // declarar las variantes
        val lado1=findViewById<EditText>( R.id.et_Lado1)
        val lado2=findViewById<EditText>( R.id.et_Lado2)
        val lado3=findViewById<EditText>( R.id.et_Lado3)
        val btnVerificar=findViewById<Button>( R.id.btnVerificar)
        val tipo=findViewById<TextView>(R.id.tvTipo)

        //Evento clic del boton
        btnVerificar.setOnClickListener {
            val a= lado1.text.toString().toDouble()
            val b= lado2.text.toString().toDouble()
            val c= lado3.text.toString().toDouble()

            if (a==null || b==null ||c==null){
                tipo.text="Ingrese valores validos"
                return@setOnClickListener
            }
            //validar si forman un triangulo
            if(a+b<=c || a+c<=b || b+c<=a){
                tipo.text="No es un triangulo valido"
            }else{
                val tipos= when{
                    a==b && b==c -> "triangulo es equilatero"
                    a==b || a==c || b==c -> "Triangulo es isoceles"
                    else -> "triangulo escaleno"
                }
                tipo.text=tipos;
            }
        }



        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}