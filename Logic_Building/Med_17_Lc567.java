class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int left=0;
        int right=0;

        int[] freq=new int[26];
        ArrayDeque<Character> arr=new ArrayDeque<>();

        for(int i=0; i<s1.length(); i++){
            freq[s1.charAt(i)-'a']++;
        }

        while(right<s2.length()){
            if(arr.size()==s1.length()){
                return true;
            }

            if(freq[s2.charAt(right)-'a']!=0){
                freq[s2.charAt(right)-'a']--;
                arr.add(s2.charAt(right));
                right++;
            }else if(arr.size()!=0){
                freq[arr.getFirst()-'a']++;
                arr.removeFirst();
                left++;
            }else{
                right++;
                left++;
            }

            if(arr.size()==s1.length()){
                return true;
            }
        }
        return false;
    }
}
