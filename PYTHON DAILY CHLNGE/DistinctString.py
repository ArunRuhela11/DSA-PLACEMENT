from typing import List

class Solution:
    def KthDistinctString(self,arr:List[str], k:int)-> str:

        freq={}

        for val in arr:
         freq[val]= freq.get(val, 0)+1

        for key, value in freq.items():
           if  value==1:
              k-=1
              if k==0:
                 return key
        return ""

obj= Solution() 

arr= ["d","b","d","a","c","b"]

print(obj.KthDistinctString(arr,2))
  

