package com.example.practica;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class InscritosAdapter extends RecyclerView.Adapter<InscritosAdapter.InscritosViewHolder> {
    private List<Inscritos> listaInscritos;
    public InscritosAdapter(List<Inscritos> listaInscritos){
        this.listaInscritos = listaInscritos;
    }

    @NonNull
    @Override
    public InscritosViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View item = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_inscritos, parent, false);
        return new InscritosViewHolder(item);
    }

    @Override
    public void onBindViewHolder(@NonNull InscritosViewHolder holder, int position) {
        Inscritos inscritos = listaInscritos.get(position);
        holder.bind(inscritos);
    }

    @Override
    public int getItemCount() {
        return listaInscritos.size();
    }

    public class InscritosViewHolder extends RecyclerView.ViewHolder{
        private TextView codigoT, nameT, edadT;
        public InscritosViewHolder(@NonNull View itemView) {
            super(itemView);
            codigoT = itemView.findViewById(R.id.tvCodigo);
            nameT = itemView.findViewById(R.id.tvName);
            edadT = itemView.findViewById(R.id.tvEdad);
        }

        public void bind(Inscritos inscritos) {
            codigoT.setText(inscritos.getCodigo());
            nameT.setText(inscritos.getNombre());
            edadT.setText("Edad: " + inscritos.getEdad());
        }
    }
}
