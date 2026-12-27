class Solution:
    def trafficSignal(self, timer:int)-> str:

        if timer==0: return "Green" 

        if timer==30: return "Orange"

        if 30<timer<=90 : return "Red"

        return "Invalid"

obj= Solution()

print(obj.trafficSignal(0))
print(obj.trafficSignal(30))
print(obj.trafficSignal(50))
print(obj.trafficSignal(100))
