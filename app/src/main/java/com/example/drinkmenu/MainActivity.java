package com.example.drinkmenu;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.drinkmenu.model.Drink;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private DrinkAdapter drinkAdapter;
    private ArrayList<Drink> drinkList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new GridLayoutManager(this, 1));
        recyclerView.setHasFixedSize(true);

        // Initialize drink list with sample data
        initializeDrinkList();

        // Set up adapter
        drinkAdapter = new DrinkAdapter(this, drinkList);
        recyclerView.setAdapter(drinkAdapter);
    }

    private void initializeDrinkList() {
        drinkList = new ArrayList<>();

        // Sample drink data (using android.R.drawable placeholders)
        drinkList.add(new Drink(
            "เอสเปรสโซ่",
            45,
            "กาแฟเข้มข้นสไตล์อิตาเลียน ชงจากเมล็ดกาแฟคุณภาพพรีเมียม ให้รสชาติเข้มข้นและหอมกรุ่น",
            android.R.drawable.ic_menu_gallery
        ));

        drinkList.add(new Drink(
            "คาปูชิโน่",
            55,
            "เอสเปรสโซ่ผสมนมสดและฟองนมนุ่มละมุน โรยด้วยผงโกโก้หอมหวาน",
            android.R.drawable.ic_menu_gallery
        ));

        drinkList.add(new Drink(
            "ลาเต้",
            60,
            "เอสเปรสโซ่ผสมนมสดอุ่นๆ ให้รสชาติกลมกล่อม เหมาะสำหรับทุกวัน",
            android.R.drawable.ic_menu_gallery
        ));

        drinkList.add(new Drink(
            "มอคค่า",
            65,
            "กาแฟผสมช็อกโกแลต ราดด้วยวิปครีม รสชาติหวานละมุน",
            android.R.drawable.ic_menu_gallery
        ));

        drinkList.add(new Drink(
            "อเมริกาโน่",
            50,
            "เอสเปรสโซ่ผสมน้ำร้อน ให้รสชาติกาแฟที่เข้มข้นแต่ไม่หนักจนเกินไป",
            android.R.drawable.ic_menu_gallery
        ));

        drinkList.add(new Drink(
            "ชาเขียวนมสด",
            55,
            "ชาเขียวญี่ปุ่นแท้ผสมนมสด หวานน้อย เหมาะสำหรับคนรักสุขภาพ",
            android.R.drawable.ic_menu_gallery
        ));

        drinkList.add(new Drink(
            "ชานมไข่มุก",
            60,
            "ชานมสไตล์ไต้หวัน ใส่ไข่มุกนุ่มเหนียว หวานมันกำลังดี",
            android.R.drawable.ic_menu_gallery
        ));

        drinkList.add(new Drink(
            "น้ำส้มคั้น",
            45,
            "น้ำส้มสดคั้นใหม่ทุกวัน เต็มไปด้วยวิตามินซี สดชื่นเติมพลัง",
            android.R.drawable.ic_menu_gallery
        ));

        drinkList.add(new Drink(
            "สมูทตี้มะม่วง",
            70,
            "มะม่วงสุกหอมหวานปั่นกับน้ำแข็ง เนียนนุ่ม ให้รสชาติธรรมชาติของผลไม้",
            android.R.drawable.ic_menu_gallery
        ));

        drinkList.add(new Drink(
            "โกโก้เย็น",
            50,
            "โกโก้แท้ผสมนมสด เย็นสดชื่น หอมหวานกำลังดี",
            android.R.drawable.ic_menu_gallery
        ));
    }
}
