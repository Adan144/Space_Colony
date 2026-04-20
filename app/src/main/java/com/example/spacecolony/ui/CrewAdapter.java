package com.example.spacecolony.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.spacecolony.R;
import com.example.spacecolony.model.CrewMember;

import java.util.ArrayList;
import java.util.List;

public class CrewAdapter extends RecyclerView.Adapter<CrewAdapter.ViewHolder> {

    private List<CrewMember> crewList;
    private List<Boolean> selected;

    public CrewAdapter(List<CrewMember> crewList) {
        this.crewList = crewList;
        this.selected = new ArrayList<>();
        for (int i = 0; i < crewList.size(); i++) selected.add(false);
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_crew, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        CrewMember cm = crewList.get(position);

        holder.tvInfo.setText(
                cm.getDisplayName()
                        + "\nSkill=" + cm.getSkill()
                        + "  Res=" + cm.getResilience()
                        + "  XP=" + cm.getXP()
                        + "  HP=" + cm.getEnergy() + "/" + cm.getMaxEnergy()
        );

        // ADDED: set crew image based on specialization
        switch (cm.getSpecialization()) {
            case "Pilot":     holder.imgCrew.setImageResource(R.drawable.pilot);     break;
            case "Engineer":  holder.imgCrew.setImageResource(R.drawable.engineer);  break;
            case "Medic":     holder.imgCrew.setImageResource(R.drawable.medic);     break;
            case "Scientist": holder.imgCrew.setImageResource(R.drawable.scientist); break;
            default:          holder.imgCrew.setImageResource(R.drawable.soldier);   break;
        }

        holder.checkBox.setOnCheckedChangeListener(null);
        holder.checkBox.setChecked(selected.get(position));
        holder.checkBox.setOnCheckedChangeListener((btn, isChecked) ->
                selected.set(position, isChecked));
    }

    @Override
    public int getItemCount() { return crewList.size(); }

    public List<CrewMember> getSelectedCrew() {
        List<CrewMember> result = new ArrayList<>();
        for (int i = 0; i < crewList.size(); i++) {
            if (selected.get(i)) result.add(crewList.get(i));
        }
        return result;
    }

    public void resetSelections() {
        selected.clear();
        for (int i = 0; i < crewList.size(); i++) selected.add(false);
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvInfo;
        CheckBox checkBox;
        ImageView imgCrew; // ADDED

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvInfo   = itemView.findViewById(R.id.tvCrewInfo);
            checkBox = itemView.findViewById(R.id.checkBoxCrew);
            imgCrew  = itemView.findViewById(R.id.imgCrew); // ADDED
        }
    }
}