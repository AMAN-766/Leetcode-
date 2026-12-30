class Solution {
    public String kthDistinct(String[] arr, int k) {
        int count=0;
        int n=arr.length;
        for(int i=0;i<n;i++){
            boolean found=true;
            for(int j=0;j<n;j++){
                if(i!=j&&arr[i].equals(arr[j])){
                    found =false;
                    break;
                }
            }
            if(found){
                count++;
            }
            if(count==k){
                return arr[i];
            }
        }
        return "";
    }
}