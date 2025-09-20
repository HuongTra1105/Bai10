package com.example.bai10;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
public class BienLaiAdapter extends RecyclerView.Adapter<BienLaiAdapter.ViewHolder123> {
    private List<BienLai> list123;
    public BienLaiAdapter(List<BienLai> list123) {
        this.list123 = list123;
    }
    @NonNull
    @Override
    public ViewHolder123 onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v123 = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_bienlai, parent, false);
        return new ViewHolder123(v123);
    }
    @Override
    public void onBindViewHolder(@NonNull ViewHolder123 holder, int position) {
        BienLai bl123 = list123.get(position);
        holder.tvTenChuHo123.setText("Chủ hộ: " + bl123.getTenChuHo123());
        holder.tvSoNha123.setText("Số nhà: " + bl123.getSoNha123());
        holder.tvMaCongTo123.setText("Mã công tơ: " + bl123.getMaCongTo123());
        holder.tvChiSoCu123.setText("Chỉ số cũ: " + bl123.getChiSoCu123());
        holder.tvChiSoMoi123.setText("Chỉ số mới: " + bl123.getChiSoMoi123());
        holder.tvTien123.setText("Tiền: " + bl123.getTien123() + " VND");
    }
    @Override
    public int getItemCount() {
        return list123.size();
    }
    static class ViewHolder123 extends RecyclerView.ViewHolder {
        TextView tvTenChuHo123, tvSoNha123, tvMaCongTo123,
                tvChiSoCu123, tvChiSoMoi123, tvTien123;
        ViewHolder123(View itemView123) {
            super(itemView123);
            tvTenChuHo123 = itemView123.findViewById(R.id.tvTenChuHo123);
            tvSoNha123 = itemView123.findViewById(R.id.tvSoNha123);
            tvMaCongTo123 = itemView123.findViewById(R.id.tvMaCongTo123);
            tvChiSoCu123 = itemView123.findViewById(R.id.tvChiSoCu123);
            tvChiSoMoi123 = itemView123.findViewById(R.id.tvChiSoMoi123);
            tvTien123 = itemView123.findViewById(R.id.tvTien123);
        }
    }
}
