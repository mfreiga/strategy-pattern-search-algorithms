package de.tum.in.ase.eist;

import java.util.List;

public class BinarySearch implements SearchStrategy {

    @Override
    public int performSearch(List<Chapter> chapters, String name){
        return binarySearch(chapters, name);
    }

    // while x not found
    //      if upperBound < lowerBound
    //         EXIT: x does not exists.
    //
    //      set midPoint = lowerBound + ( upperBound - lowerBound ) / 2
    //
    //      if A[midPoint] < x
    //         set lowerBound = midPoint + 1
    //
    //      if A[midPoint] > x
    //         set upperBound = midPoint - 1
    //
    //      if A[midPoint] = x
    //         EXIT: x found at location midPoint
    //   end while
    //end procedure
    private int binarySearch(List<Chapter> chapters, String name){
        var n = chapters.size() - 1;

        var lowerBound = 0;
        var upperBound = n;

        var result = -1;

        var flag = false;

        while(!flag){
            var midPoint = lowerBound + (upperBound - lowerBound) / 2;
            if (lowerBound > upperBound){
                return -1;
            }



            if(chapters.get(midPoint).getName().compareTo(name) < 0 ){
                lowerBound = midPoint + 1;
            }

            if(chapters.get(midPoint).getName().compareTo(name) > 0 ){
                upperBound = midPoint - 1;
            }

            if(chapters.get(midPoint).getName().equals(name)){
                flag = true;
                result = chapters.get(midPoint).getPageNumber();
            }

        }

return result;
    }
}
