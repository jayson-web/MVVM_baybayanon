package com.example.myapplicationmvvm;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

public class FoodViewHolder extends RecyclerView.ViewHolder {


    ImageView imageView;
    TextView foodName, foodPrice;


    public FoodViewHolder(@NonNull View itemView) {
        super(itemView);
        imageView = itemView.findViewById(R.id.imgFood);
        foodName = itemView.findViewById(R.id.txtFoodName);
        foodPrice = itemView.findViewById(R.id.txtFoodPrice);
    }
}
