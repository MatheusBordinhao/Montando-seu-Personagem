package br.ifsul.montandoopersonagem;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.Spinner;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private ImageView imgHead, imgBody, imgFace;

    private int[] heads = { R.drawable.head1, R.drawable.head2 };
    private int[] bodies = { R.drawable.body1, R.drawable.body2 };
    private int[] faces = { R.drawable.face1, R.drawable.face2 };

    private String[] headLabels = { "Head 1", "Head 2" };
    private String[] bodyLabels = { "Body 1", "Body 2" };
    private String[] faceLabels = { "Face 1", "Face 2" };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        imgHead = findViewById(R.id.img_head);
        imgBody = findViewById(R.id.img_body);
        imgFace = findViewById(R.id.img_face);

        Spinner spinnerHead = findViewById(R.id.spinner_head);
        Spinner spinnerBody = findViewById(R.id.spinner_body);
        Spinner spinnerFace = findViewById(R.id.spinner_face);

        // Cria os adapters para os spinners
        spinnerHead.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, headLabels));
        spinnerBody.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, bodyLabels));
        spinnerFace.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, faceLabels));

        // Listener: cabeça
        spinnerHead.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                imgHead.setImageResource(heads[position]);
            }
            public void onNothingSelected(AdapterView<?> parent) {}
        });

        // Listener: corpo
        spinnerBody.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                imgBody.setImageResource(bodies[position]);
            }
            public void onNothingSelected(AdapterView<?> parent) {}
        });

        // Listener: rosto
        spinnerFace.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                imgFace.setImageResource(faces[position]);
            }
            public void onNothingSelected(AdapterView<?> parent) {}
        });

        // Inicialização com a primeira imagem
        imgHead.setImageResource(heads[0]);
        imgBody.setImageResource(bodies[0]);
        imgFace.setImageResource(faces[0]);
    }
}

