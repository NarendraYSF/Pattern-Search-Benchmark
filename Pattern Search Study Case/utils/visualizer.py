"""
Visualization utilities for pattern search algorithms.

Provides step-by-step visualization of how algorithms work,
showing comparisons, matches, and shifts.
"""

from typing import List, Dict, Callable
from colorama import Fore, Back, Style, init

# Initialize colorama for Windows support
init(autoreset=True)


def visualize_search(text: str, pattern: str, algorithm_name: str, 
                    matches: List[int], steps: List[dict] = None) -> None:
    """
    Visualize the search results with colored output.
    
    Args:
        text: The text that was searched
        pattern: The pattern that was searched for
        algorithm_name: Name of the algorithm used
        matches: List of match positions
        steps: Optional list of algorithm steps for detailed visualization
    """
    print(f"\n{Fore.CYAN}{'='*80}")
    print(f"{Fore.CYAN}{algorithm_name.upper()} ALGORITHM")
    print(f"{Fore.CYAN}{'='*80}{Style.RESET_ALL}\n")
    
    print(f"{Fore.YELLOW}Text:{Style.RESET_ALL}    {text}")
    print(f"{Fore.YELLOW}Pattern:{Style.RESET_ALL} {pattern}")
    print(f"{Fore.YELLOW}Length:{Style.RESET_ALL}  text={len(text)}, pattern={len(pattern)}\n")
    
    if matches:
        print(f"{Fore.GREEN}✓ Found {len(matches)} match(es) at position(s): {matches}{Style.RESET_ALL}")
        
        # Highlight matches in text
        highlighted = list(text)
        for match_pos in matches:
            for i in range(len(pattern)):
                if match_pos + i < len(text):
                    highlighted[match_pos + i] = f"{Back.GREEN}{Fore.BLACK}{text[match_pos + i]}{Style.RESET_ALL}"
        
        print(f"\n{Fore.YELLOW}Highlighted:{Style.RESET_ALL}")
        print(''.join(highlighted))
        
        # Show matches with visual markers
        print(f"\n{Fore.YELLOW}Visual Representation:{Style.RESET_ALL}")
        print(text)
        for match_pos in matches:
            print(' ' * match_pos + f"{Fore.GREEN}{'^' * len(pattern)}{Style.RESET_ALL} (pos {match_pos})")
    else:
        print(f"{Fore.RED}✗ No matches found{Style.RESET_ALL}")
    
    print(f"\n{Fore.CYAN}{'='*80}{Style.RESET_ALL}\n")


def print_algorithm_steps(algorithm_name: str, steps: List[dict], 
                         text: str, pattern: str, max_steps: int = 50) -> None:
    """
    Print detailed step-by-step execution of an algorithm.
    
    Args:
        algorithm_name: Name of the algorithm
        steps: List of step dictionaries from algorithm execution
        text: The text being searched
        pattern: The pattern being searched for
        max_steps: Maximum number of steps to display
    """
    print(f"\n{Fore.CYAN}{'='*80}")
    print(f"{Fore.CYAN}STEP-BY-STEP: {algorithm_name.upper()}")
    print(f"{Fore.CYAN}{'='*80}{Style.RESET_ALL}\n")
    
    print(f"Text:    {text}")
    print(f"Pattern: {pattern}\n")
    
    displayed_steps = min(len(steps), max_steps)
    
    for idx, step in enumerate(steps[:displayed_steps]):
        print(f"{Fore.YELLOW}Step {idx + 1}:{Style.RESET_ALL}")
        
        # Different visualization based on algorithm
        if 'window_start' in step:
            # For algorithms that use a window (Boyer-Moore, Rabin-Karp)
            window_start = step['window_start']
            
            # Show text with window highlighted
            text_visual = list(' ' * len(text))
            text_visual[window_start:window_start + len(pattern)] = list(pattern)
            
            print(f"  Text:    {text}")
            print(f"  Window:  {' ' * window_start}{Fore.CYAN}{''.join(text_visual[window_start:window_start + len(pattern)])}{Style.RESET_ALL}")
            
        if 'text_pos' in step and 'pattern_pos' in step:
            text_pos = step['text_pos']
            pattern_pos = step['pattern_pos']
            
            if step.get('match'):
                color = Fore.GREEN
                symbol = '✓'
            else:
                color = Fore.RED
                symbol = '✗'
            
            print(f"  Position: text[{text_pos}]='{step.get('text_char', '?')}' vs pattern[{pattern_pos}]='{step.get('pattern_char', '?')}' {color}{symbol}{Style.RESET_ALL}")
        
        if 'action' in step:
            print(f"  Action:   {step['action']}")
        
        if 'hash_match' in step:
            # Rabin-Karp specific
            print(f"  Text Hash:    {step['text_hash']}")
            print(f"  Pattern Hash: {step['pattern_hash']}")
            if step['hash_match']:
                print(f"  {Fore.GREEN}Hash Match!{Style.RESET_ALL}")
            else:
                print(f"  {Fore.RED}Hash Mismatch{Style.RESET_ALL}")
        
        print()
    
    if len(steps) > max_steps:
        print(f"{Fore.YELLOW}... ({len(steps) - max_steps} more steps omitted){Style.RESET_ALL}\n")
    
    print(f"{Fore.CYAN}{'='*80}{Style.RESET_ALL}\n")


def create_ascii_visualization(text: str, pattern: str, position: int, 
                              match: bool = False) -> str:
    """
    Create ASCII art visualization of pattern matching at a position.
    
    Args:
        text: The text
        pattern: The pattern
        position: Current position in text
        match: Whether this is a match
        
    Returns:
        Multi-line string with visualization
    """
    lines = []
    
    # Text line
    lines.append(f"Text:    {text}")
    
    # Pattern line with alignment
    pattern_line = ' ' * (9 + position) + pattern
    if match:
        lines.append(f"Pattern: {' ' * position}{Fore.GREEN}{pattern}{Style.RESET_ALL}")
    else:
        lines.append(f"Pattern: {' ' * position}{pattern}")
    
    # Pointer line
    pointer_line = ' ' * (9 + position) + '^'
    lines.append(f"         {' ' * position}^")
    
    return '\n'.join(lines)


def visualize_comparison_matrix(text: str, pattern: str, 
                               comparisons: List[tuple]) -> None:
    """
    Create a matrix showing all character comparisons.
    
    Args:
        text: The text
        pattern: The pattern
        comparisons: List of (text_idx, pattern_idx, match) tuples
    """
    print(f"\n{Fore.CYAN}Comparison Matrix:{Style.RESET_ALL}\n")
    
    # Header
    print("    ", end="")
    for char in text:
        print(f"{char:2}", end="")
    print("\n")
    
    # Matrix
    for p_idx, p_char in enumerate(pattern):
        print(f"{p_char} | ", end="")
        for t_idx in range(len(text)):
            # Check if this comparison was made
            compared = any(c[0] == t_idx and c[1] == p_idx for c in comparisons)
            matched = any(c[0] == t_idx and c[1] == p_idx and c[2] for c in comparisons)
            
            if matched:
                print(f"{Fore.GREEN}✓{Style.RESET_ALL} ", end="")
            elif compared:
                print(f"{Fore.RED}✗{Style.RESET_ALL} ", end="")
            else:
                print(". ", end="")
        print()
    
    print()


def generate_performance_report(algorithm_results: Dict[str, dict]) -> None:
    """
    Generate a formatted performance report comparing algorithms.
    
    Args:
        algorithm_results: Dictionary with algorithm names as keys and
                          performance metrics as values
    """
    from tabulate import tabulate
    
    print(f"\n{Fore.CYAN}{'='*80}")
    print(f"{Fore.CYAN}PERFORMANCE COMPARISON REPORT")
    print(f"{Fore.CYAN}{'='*80}{Style.RESET_ALL}\n")
    
    # Prepare table data
    headers = ["Algorithm", "Time (ms)", "Comparisons", "Matches Found", "Efficiency"]
    rows = []
    
    for algo_name, results in algorithm_results.items():
        time_ms = results.get('time', 0) * 1000
        comparisons = results.get('comparisons', 0)
        matches = len(results.get('matches', []))
        efficiency = results.get('efficiency_score', 'N/A')
        
        rows.append([
            algo_name,
            f"{time_ms:.4f}",
            comparisons,
            matches,
            f"{efficiency:.2f}" if isinstance(efficiency, (int, float)) else efficiency
        ])
    
    print(tabulate(rows, headers=headers, tablefmt="grid"))
    print()
    
    # Find best performer
    best_time = min(algorithm_results.values(), 
                   key=lambda x: x.get('time', float('inf')))
    best_algo = [k for k, v in algorithm_results.items() if v == best_time][0]
    
    print(f"{Fore.GREEN}⚡ Fastest: {best_algo} ({best_time.get('time', 0)*1000:.4f} ms){Style.RESET_ALL}\n")


if __name__ == "__main__":
    # Demo visualization
    text = "AABAACAADAABAABA"
    pattern = "AABA"
    matches = [0, 9, 12]
    
    visualize_search(text, pattern, "KMP", matches)
    
    # Demo comparison matrix
    comparisons = [(0, 0, True), (1, 1, True), (2, 2, False), (3, 0, True)]
    visualize_comparison_matrix("AABAA", "AAB", comparisons)

