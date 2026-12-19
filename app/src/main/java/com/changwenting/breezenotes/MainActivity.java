package com.changwenting.breezenotes;

import android.app.Activity;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.InputFilter;
import android.view.Gravity;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

public final class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        SharedPreferences prefs = getSharedPreferences("notes", MODE_PRIVATE);
        int padding = Math.round(24 * getResources().getDisplayMetrics().density);
        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(padding, padding, padding, padding);
        TextView title = new TextView(this);
        title.setText(R.string.app_name);
        title.setTextSize(28);
        layout.addView(title);
        TextView intro = new TextView(this);
        intro.setText(R.string.intro);
        layout.addView(intro);
        EditText editor = new EditText(this);
        editor.setId(1001);
        editor.setHint(R.string.hint);
        editor.setGravity(Gravity.TOP | Gravity.START);
        editor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(NoteText.MAX_LENGTH)});
        editor.setInputType(android.text.InputType.TYPE_CLASS_TEXT
                | android.text.InputType.TYPE_TEXT_FLAG_MULTI_LINE
                | android.text.InputType.TYPE_TEXT_FLAG_CAP_SENTENCES);
        editor.setText(prefs.getString("text", ""));
        layout.addView(editor, new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, 0, 1));
        Button save = new Button(this);
        save.setText(R.string.save);
        save.setOnClickListener(view -> {
            String value = NoteText.normalize(editor.getText().toString());
            prefs.edit().putString("text", value).apply();
            editor.setText(value);
            Toast.makeText(this, R.string.saved, Toast.LENGTH_SHORT).show();
        });
        layout.addView(save);
        Button clear = new Button(this);
        clear.setText(R.string.clear);
        clear.setOnClickListener(view -> {
            prefs.edit().remove("text").apply();
            editor.setText("");
            Toast.makeText(this, R.string.cleared, Toast.LENGTH_SHORT).show();
        });
        layout.addView(clear);
        setContentView(layout);
    }
}
