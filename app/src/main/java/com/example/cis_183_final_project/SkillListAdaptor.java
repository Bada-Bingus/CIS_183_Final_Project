package com.example.cis_183_final_project;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.ArrayList;

public class SkillListAdaptor extends ArrayAdapter<Skills> {

    public SkillListAdaptor(Context context, ArrayList<Skills> skills) {
        super(context, 0, skills);
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        View listItemView = convertView;
        if (listItemView == null) {
            listItemView = LayoutInflater.from(getContext()).inflate(
                    R.layout.skill_cell, parent, false);
        }

        Skills currentSkill = getItem(position);

        TextView skillNameTextView = listItemView.findViewById(R.id.tv_v_cell_skill_skill);
        TextView skillLevelTextView = listItemView.findViewById(R.id.tv_v_cell_skill_level);

        if (currentSkill != null) {
            skillNameTextView.setText(currentSkill.getSkillName());
            skillLevelTextView.setText(String.valueOf(currentSkill.getSkillLevel()));
        }

        return listItemView;
    }
}
