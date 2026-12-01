import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import com.example.pharmaecomapp.models.Category
import com.example.pharmaecomapp.R

class CategoryActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_category)

        val id = findViewById<EditText>(R.id.etId)
        val category = findViewById<EditText>(R.id.etCategory)
        val image = findViewById<EditText>(R.id.etImageResId)
        val duree = findViewById<EditText>(R.id.etDuree)
        val ajouter = findViewById<Button>(R.id.btnAddCategory)

        ajouter.setOnClickListener {

            val i = id.text.toString().toInt()
            val nom = category.text.toString()
            val img = image.text.toString().toInt()
            val d = duree.text.toString().toInt()

            val cat = Category(i, nom, img, d)

            id.text.clear()
            category.text.clear()
            image.text.clear()
            duree.text.clear()
        }
    }
}