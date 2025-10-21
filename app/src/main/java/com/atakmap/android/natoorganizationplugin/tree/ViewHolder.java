package com.atakmap.android.natoorganizationplugin.tree;


import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import com.atakmap.android.natoorganizationplugin.R;

public class ViewHolder {
    public TextView textView;
    public ImageView imageView;

    public ViewHolder(View view) {
        textView = view.findViewById(R.id.node_text_view);
        imageView = view.findViewById(R.id.node_image_view);
    }
}
