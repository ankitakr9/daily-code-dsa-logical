import java.util.TreeMap;

public class MeetingRoomsII {
    public static void main(String[] args) {
        int arr[][]=new int[3][2];
        arr[0][0]=0;
        arr[0][1]=30;
        arr[1][0]=5;
        arr[1][1]=10;
        arr[2][0]=15;
        arr[2][1]=20;

        System.out.println(minMeetingRooms(arr));



    }
    public static int minMeetingRooms(int[][] arr) {
       TreeMap<Integer,Integer> map=new TreeMap<>();
       int ans=0, count=0;
       for(int []i :arr){
        int start=i[0];
        int end=i[1];
        map.put(start,map.getOrDefault(start,0)+1);
        map.put(end,map.getOrDefault(end,0)-1);
       }
       for(int val :map.values()){
        count+=val;
        ans=Math.max(ans,count);
       }
       return ans;
    }
}
