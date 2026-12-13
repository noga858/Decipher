package noga.example.decipher;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;

public class Screen8 extends AppCompatActivity {

    // למחוק בfragment בעיצוב את שתי השורות האחרונות בהמשך


    // למחוק מה שהולך כאן אחכ, רק כדי לבדוק שהתצוגה של הפרגמנט עובדת

    TextView tab_victories, tab_single, tab_multi;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.screen8);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        tab_victories = findViewById(R.id.s8_tab_victories);
        tab_single = findViewById(R.id.s8_tab_single);
        tab_multi = findViewById(R.id.s8_tab_multi);

        // ===== מציגים את לוח הניצחונות בפתיחת המסך =====
        if (savedInstanceState == null) {
            showTab(tab_victories, new Fragment_multiplayer());
        }

        // ===== מעבר בין הטבלאות בלחיצה על טאב =====
        tab_victories.setOnClickListener(v -> showTab(tab_victories, new Fragment_victories()));
        tab_single.setOnClickListener(v -> showTab(tab_single, new Fragment_singleplayer()));
        tab_multi.setOnClickListener(v -> showTab(tab_multi, new Fragment_multiplayer()));
    }

    // מציגה את הפרגמנט ומסמנת את הטאב שנלחץ (הרקע שלו משתנה לפי s8_tab_background)
    private void showTab(View tab, Fragment fragment) {
        tab_victories.setSelected(false);
        tab_single.setSelected(false);
        tab_multi.setSelected(false);
        tab.setSelected(true);

        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.s8_fragment_container, fragment)
                .commit();
    }
}
