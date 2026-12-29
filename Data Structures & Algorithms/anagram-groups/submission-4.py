class Solution:
    def groupAnagrams(self, strs: List[str]) -> List[List[str]]:
        anagrams = []
        for s in strs:
            r = [False]
            d = {}
            for l in s:
                if l in d:
                    d[l] += 1
                else:
                    d[l] = 0
            for i in range(0,len(anagrams)):
                t = {}
                for l in anagrams[i][0]:
                    if l in t:
                        t[l] += 1
                    else:
                        t[l] = 0
                if t == d:
                    r = [True, i]
            if r[0]:
                anagrams[r[-1]].append(s)
            else:
                anagrams.append([s])
        return anagrams
