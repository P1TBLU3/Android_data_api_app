package com.example.easymeals;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.List;
import com.bumptech.glide.Glide;
import android.widget.ImageView;

public class CustomAdapter extends BaseAdapter {
    private Context context;
    private List<Alimento> alimentos;
    private LayoutInflater inflater;

    public CustomAdapter(Context context, List<Alimento> alimentos) {
        this.context = context;
        this.alimentos = alimentos;
        inflater = LayoutInflater.from(context);
    }

    @Override
    public int getCount() {
        return alimentos.size();
    }

    @Override
    public Object getItem(int position) {
        return alimentos.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        ViewHolder holder;
        if (convertView == null) {
            convertView = inflater.inflate(R.layout.elementos_lista_p3, parent, false);
            holder = new ViewHolder();
            holder.countryTextView = convertView.findViewById(R.id.textView);
            holder.iconImageView = convertView.findViewById(R.id.icon);
            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        Alimento alimento = alimentos.get(position);
        holder.countryTextView.setText(alimento.getNombre());

        // Cargar la imagen desde la URL utilizando Glide
        Glide.with(context)
                .load(alimento.getImagenId()) // Aquí asumo que tienes un método getUrlImagen() en tu clase Alimento
                .into(holder.iconImageView);

        return convertView;
    }

    static class ViewHolder {
        TextView countryTextView;
        ImageView iconImageView;
    }
}