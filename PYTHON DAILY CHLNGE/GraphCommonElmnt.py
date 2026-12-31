
from typing import List

class Soution:
    def GraphCommonElmnt(self, edges:List[List[int]] ) ->int:

     x=edges[0][0]
     y= edges[0][1]

     if edges[1][0]==x or edges[1][1]==x:
      return x

     return y

obj= Soution()

edges= [[1,2],[2,3],[4,2]]

print(obj.GraphCommonElmnt(edges))

