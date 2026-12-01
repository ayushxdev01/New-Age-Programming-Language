package main

import "fmt"

func main() {
	var n int
	fmt.Scan(&n)

	s := make([]int, n)
	for i := 0; i < n; i++ {
		fmt.Scan(&s[i])
	}
	fmt.Println("Slice:", s)

	minVal, maxVal := s[0], s[0]
	freq := make(map[int]int)
	for _, x := range s {
		if x < minVal {
			minVal = x
		}
		if x > maxVal {
			maxVal = x
		}
		freq[x]++
	}
	fmt.Println("Min:", minVal, "Max:", maxVal)
	fmt.Println("Count:", freq)

	var idx int
	fmt.Scan(&idx)
	if idx < 0 || idx >= len(s) {
		fmt.Println("Invalid index")
		return
	}
	s = append(s[:idx], s[idx+1:]...)
	fmt.Println("Updated:", s)

}
