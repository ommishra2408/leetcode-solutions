class Solution {
    public int minLights(int[] lights) {
        int count = 0;
        int n = lights.length;
        int[] end = new int[n];

        for(int i = 0; i < n; i++){
            if(lights[i] > 0){
                int l = Math.max(0, i - lights[i]);
                int r = Math.min(n - 1, i + lights[i]);

                end[l] = Math.max(end[l], r + 1);
            }
        }

        int reach = 0;

        for(int i = 0; i < n; i++){
            reach = Math.max(reach, end[i]);

            if(i >= reach){
                count++;
                reach = i + 3;
            }
        }

        return count;
    }
}