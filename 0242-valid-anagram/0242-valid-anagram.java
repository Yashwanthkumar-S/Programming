class Solution {
    public boolean isAnagram(String s, String t) {
        char f[]=s.toCharArray();
        char a[]=t.toCharArray();

        Arrays.sort(f);
        Arrays.sort(a);
        if(Arrays.equals(a,f)){
            return true;
        }
        else{
            return false;
        }

    }
}