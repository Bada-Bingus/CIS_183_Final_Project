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

public class BossDropAdaptor extends ArrayAdapter<BossDrops> {

    public BossDropAdaptor(Context c, ArrayList<BossDrops> bossDrops) {
        super(c, 0, bossDrops);
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        View listItemView = convertView;
        if (listItemView == null) {
            listItemView = LayoutInflater.from(getContext()).inflate(
                    R.layout.boss_drop_cell, parent, false);
        }

        BossDrops currentBossDrop = getItem(position);

        TextView itemNameTV = listItemView.findViewById(R.id.tv_v_cell_bdrop_item);
        TextView bossNameTV = listItemView.findViewById(R.id.tv_v_cell_bdrop_boss);
        TextView dropRarityTV = listItemView.findViewById(R.id.tv_v_cell_bdrop_dropchance);

        if (currentBossDrop != null) {
            itemNameTV.setText(currentBossDrop.getItemName());
            bossNameTV.setText(currentBossDrop.getBossName());
            dropRarityTV.setText(String.format("%.4f%%", currentBossDrop.getDropRarity()));
        }

        return listItemView;
    }
}
