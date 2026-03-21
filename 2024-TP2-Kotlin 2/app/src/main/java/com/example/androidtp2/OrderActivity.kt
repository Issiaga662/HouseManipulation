import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import com.example.projet.R

class OrderActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_order)
    }

    public fun goToOrders(view: View)
    {
        finish();
    }
}