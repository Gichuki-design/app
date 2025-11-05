package com.example.bottonnav.ui.form;

import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.example.bottonnav.databinding.FragmentFormBinding;
import com.loopj.android.http.AsyncHttpClient;
import com.loopj.android.http.AsyncHttpResponseHandler;
import com.loopj.android.http.RequestParams;

import cz.msebera.android.httpclient.Header;

public class FormFragment extends Fragment {
    EditText aa,bb,cc,dd;
    String name,email,number,location;
    Button sub;

    private FragmentFormBinding binding;

    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        FormViewModel notificationsViewModel =
                new ViewModelProvider(this).get(FormViewModel.class);

        binding = FragmentFormBinding.inflate(inflater, container, false);
        View root = binding.getRoot();

        





        final EditText editText = binding.etName;
        final EditText editText1=binding.etPhone;
        final EditText editText2=binding.etEmail;
        final EditText editText3=binding.etLocation;

        sub = binding.btnSubmit;

        sub.setOnClickListener(view -> {

            name=editText.getText().toString().trim();
            number=editText1.getText().toString().trim();
            email=editText2.getText().toString().trim();
            location=editText3.getText().toString().trim();

            if (name.isEmpty() || number.isEmpty() || email.isEmpty() || location.isEmpty()) {
                Toast.makeText(requireContext(), "Please fill in all fields", Toast.LENGTH_LONG).show();
                return;
            }


            if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                Toast.makeText(requireContext(), "Enter a valid email", Toast.LENGTH_LONG).show();
                return;
            }


            if (number.length() < 10) {
                Toast.makeText(requireContext(), "Enter a valid phone number", Toast.LENGTH_LONG).show();
                return;
            }

            String url="http://192.168.137.1/form/index.php";

            AsyncHttpClient client = new AsyncHttpClient();
            RequestParams params=new RequestParams();
            params.put("name",name);
            params.put("number",number);
            params.put("email",email);
            params.put("location",location);

            client.post(url, params, new AsyncHttpResponseHandler() {
                @Override
                public void onSuccess(int i, Header[] headers, byte[] responseBody) {
                    String response = new String(responseBody);
                    Toast.makeText(requireContext(), response, Toast.LENGTH_LONG).show();
                    binding.etName.setText("");
                    binding.etPhone.setText("");
                    binding.etEmail.setText("");
                    binding.etLocation.setText("");
                    Toast.makeText(requireContext(), "Saved", Toast.LENGTH_SHORT).show();


                }

                @Override
                public void onFailure(int statusCode, Header[] headers, byte[] responseBody, Throwable error) {
                    String response = responseBody != null ? new String(responseBody) : "no response";
                    Toast.makeText(requireContext(), "Error " + statusCode + ": " + response, Toast.LENGTH_LONG).show();
                }
            });












//            Toast.makeText(getActivity(),
//                    "Name: " + name + "\nPhone: " + number + "\nEmail: " + email + "\nLocation: " + location,
//                    Toast.LENGTH_LONG).show();

        });



        return root;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}