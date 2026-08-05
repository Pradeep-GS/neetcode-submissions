class Solution:
    def findDifference(self, nums1: List[int], nums2: List[int]) -> List[List[int]]:

        s1 = set(nums1)
        s2 = set(nums2)

        te = set(s1)
      
        for i in te:
            if i in s2:
                s1.remove(i)
                s2.remove(i)
        lis = []
        lis1 = []
        lis2 = []
        for i in s1:
            lis1.append(i)
        
        for i in s2:
            lis2.append(i)
        lis.append(lis1)
        lis.append(lis2)
        return lis