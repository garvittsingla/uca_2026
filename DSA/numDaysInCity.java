import java.util.*;

public class numDaysInCity {
    public static void helper(
               Map<String, int[]> pricesPerCity,
               int numDaysInEachCity,
               int totalBudget,
               List<Integer> ans,
               int cityIndex,
               boolean[] visited,
               int daysIndex,
               int current
       ) {
   
           // Check whether all cities have been visited
           boolean allvisited = true;
   
           for (int i = 0; i < visited.length; i++) {
               if (!visited[i]) {
                   allvisited = false;
                   break;
               }
           }
   
           // All cities selected: store the total if within budget
           if (allvisited) {
               if (current <= totalBudget) {
                   ans.add(current);
               }
               return;
           }
   
           // Get the price arrays in the same order as the map
           List<int[]> cities = new ArrayList<>(pricesPerCity.values());
   
           // Try every unvisited city
           for (int i = 0; i < visited.length; i++) {
   
               if (visited[i]) continue;
   
               visited[i] = true;
   
               int[] prices = cities.get(i);
   
               // Try every valid consecutive day window in this city
               for (daysIndex = 0;
                    daysIndex <= prices.length - numDaysInEachCity;
                    daysIndex++) {
   
                   int sum = 0;
   
                   // Calculate the cost of this window
                   for (int j = daysIndex;
                        j < daysIndex + numDaysInEachCity;
                        j++) {
   
                       sum += prices[j];
                   }
   
                   // Continue only if budget is not exceeded
                   if (current + sum <= totalBudget) {
                       helper(
                               pricesPerCity,
                               numDaysInEachCity,
                               totalBudget,
                               ans,
                               i,
                               visited,
                               daysIndex,
                               current + sum
                       );
                   }
               }
   
               // Backtrack
               visited[i] = false;
           }
       }
    public static List<Integer> findAllExpenditures(
            int numDaysInEachCity,
            int totalBudget,
            Map<String, int[]> pricesPerCity) {

            List<Integer> ans = new ArrayList<>();
            boolean[] visited = new boolean[pricesPerCity.size()];
            

            helper(
                          pricesPerCity,
                          numDaysInEachCity,
                          totalBudget,
                          ans,
                          -1,
                          visited,
                          0,
                          0
                  );
        

            return ans;
    }

    public static void main(String[] args) {

        int numDaysInEachCity = 2;
        int totalBudget = 390;

        Map<String, int[]> pricesPerCity = new LinkedHashMap<>();

        pricesPerCity.put("Paris",
                new int[]{10, 20, 50, 80, 100, 20});

        pricesPerCity.put("LA",
                new int[]{90, 10, 40, 90, 12, 11});

        pricesPerCity.put("Amsterdam",
                new int[]{70, 20, 10, 30, 20, 80});

        List<Integer> result = findAllExpenditures(
                numDaysInEachCity,
                totalBudget,
                pricesPerCity
        );

        System.out.println("Possible expenditures:");
        System.out.println(result);
    }
}


// public class numDaysInCity {
//   public static void helper(int[] arr, int idx, List<Integer> inner, int numDaysInEachCity) {
// 
//     if (idx + numDaysInEachCity > arr.length) {
//       return;
//     }
// 
//     int sum = 0;
//     for (int i = 0; i < numDaysInEachCity; i++) {
//       sum += arr[idx + i];
//     }
// 
//     inner.add(sum);
//     helper(arr, idx + 1, inner, numDaysInEachCity);
//   }
//   public static void generateAnswer(List<List<Integer>> temp,int sum,int idx, int totalBudget,List<Integer> ans){
//         if(idx >= temp.size()){
//                 ans.add(sum);
//                 return;
//         }
// 
//         for(int cost : temp.get(idx)){
//                 if(sum + cost <= totalBudget){
//                         generateAnswer(temp, sum + cost, idx + 1, totalBudget, ans);
//                 }
//         }
//   }
// 
//   public static List<Integer> findAllExpenditures(int numDaysInEachCity, int totalBudget, Map<String, int[]> pricesPerCity) {
//     List<Integer> ans = new ArrayList<>();
//     List<List<Integer>> temp = new ArrayList<>();
// 
//     for (int[] arr : pricesPerCity.values()) {
//       List<Integer> inner = new ArrayList<>();
//       helper(arr, 0, inner, numDaysInEachCity);
//       temp.add(inner);
//     }
// 
//     generateAnswer(temp,0,0,totalBudget,ans);
//     
//     return ans;
//   }
// 
//   public static void main(String[] args) {
//   
//           int numDaysInEachCity = 2;
//           int totalBudget = 390;
//   
//           Map<String, int[]> pricesPerCity = new LinkedHashMap<>();
//   
//           pricesPerCity.put("Paris",
//                   new int[]{10, 20, 50, 80, 100, 20});
//   
//           pricesPerCity.put("LA",
//                   new int[]{90, 10, 40, 90, 12, 11});
//   
//           pricesPerCity.put("Amsterdam",
//                   new int[]{70, 20, 10, 30, 20, 80});
//   
//           List<Integer> result = findAllExpenditures(
//                   numDaysInEachCity,
//                   totalBudget,
//                   pricesPerCity
//           );
//   
//           System.out.println("Possible expenditures:");
//           System.out.println(result);
//       }
// }