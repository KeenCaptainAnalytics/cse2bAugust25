class Sort01{
    public static void main(String[] args) {
        int arr[] = {0,1,0,0,1,1,1,0,0,0};

        // app 3
        int i =arr.length-1;
        int k =  0;

        while(k <=  i){
            if(arr[k] == 1){
                int temp = arr[i];
                arr[i] = arr[k];
                arr[k] = temp;
                i--;
            }
            else{
                k++;
            }
        }



        // approaach 2



        // for(int i =0, k=0 ;k< arr.length; k++){
        //     if(arr[k]==0){
        //         int temp = arr[i];
        //         arr[i] = arr[k];
        //         arr[k] = temp;
        //         i++;
        //     }
        // }

        // int i =0;
        // int k =0;


        // while(k< arr.length){
        //     if(arr[k]==0){
        //         int temp = arr[k];
        //         arr[k] = arr[i];
        //         arr[i] = temp;

        //         i++;
        //     }
        //     k++;
        // }


        // approach 1
        // int count0 = 0;

        //10 - > 2 => 20 /2
        // int len = arr.size()/arr[0].size()
        // for(int i =0 ;i< arr.length ; i++){
        //     if(arr[i]==0){
        //         count0++;
        //     }
        // }

        // paste 0 
        // for(int i =0 ;i <count0 ; i++){
        //     arr[i] = 0;
        // }
        // paste 1
        // for(int i =count0 ; i<arr.length ;i++){
        //     arr[i] = 1;

        // }

        for(int ii =0 ;ii<arr.length ; ii++){
            // ptintf
            System.out.print(arr[ii]+" ");
        }
    }
}