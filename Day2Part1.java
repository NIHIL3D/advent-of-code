import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Day2Part1 {

    public static long  solution(String input) {
        long ans = 0;
        List<String> data = Arrays.asList(input.split("\n"));
        List<List<Integer>> reports = new ArrayList<>();

        for (String report : data) {
            String[] parts = report.split("\\s+");
            List<Integer> integers = new ArrayList<>();
            for (String part : parts) {
                integers.add(Integer.valueOf(part));
            }
            reports.add(integers);
        }

        for(List<Integer> report : reports){
            int reportSize = report.size();

            if(reportSize==1){
                ans++; continue;
            }

            int difference = report.get(1) - report.get(0);
            if(difference == 0) continue;

            boolean asc = difference > 0;
            boolean isSafe = true;

            for(int l = 0; l<reportSize-1; l++){
                difference = report.get(l + 1) - report.get(l);
                boolean invalidAsc = asc && (difference < 1 || difference > 3);
                boolean invalidDesc = !asc && (difference > -1 || difference < -3);
                if(invalidAsc || invalidDesc) {
                    isSafe = false;
                    break;
                }   
            }
            if(isSafe) ans++;
        }
        return ans;
    }

    public static void main(String[] args) throws IOException {
        String input = Files.readString(Paths.get("input.txt"));
        System.out.println(solution(input));
    }
}
