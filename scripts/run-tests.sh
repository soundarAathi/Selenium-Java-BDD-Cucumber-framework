#!/usr/bin/env bash
set -euo pipefail

usage() {
  cat <<'USAGE'
Usage: bash scripts/run-tests.sh [options]

Options:
  --browser NAME   Browser: chrome (default), firefox, or edge
  --headless       Run the browser without a visible UI
  --tag TAG        Run scenarios matching a Cucumber tag expression
  --base-url URL   Override the application URL
  -h, --help       Show this help

Examples:
  bash scripts/run-tests.sh --headless
  bash scripts/run-tests.sh --browser firefox --tag '@smoke'
  bash scripts/run-tests.sh --headless --base-url 'https://www.saucedemo.com/'
USAGE
}

browser="chrome"
headless=false
tag=""
base_url=""

while (($#)); do
  case "$1" in
    --browser)
      [[ $# -ge 2 ]] || { echo "Error: --browser requires a value." >&2; exit 2; }
      browser="${2,,}"
      shift 2
      ;;
    --headless)
      headless=true
      shift
      ;;
    --tag)
      [[ $# -ge 2 && -n "$2" ]] || { echo "Error: --tag requires a non-empty value." >&2; exit 2; }
      tag="$2"
      shift 2
      ;;
    --base-url)
      [[ $# -ge 2 && -n "$2" ]] || { echo "Error: --base-url requires a non-empty value." >&2; exit 2; }
      base_url="$2"
      shift 2
      ;;
    -h|--help)
      usage
      exit 0
      ;;
    *)
      echo "Error: unknown option '$1'." >&2
      usage >&2
      exit 2
      ;;
  esac
done

case "$browser" in
  chrome|firefox|edge) ;;
  *) echo "Error: unsupported browser '$browser'. Choose chrome, firefox, or edge." >&2; exit 2 ;;
esac

command=(mvn -B clean test "-Dbrowser=$browser" "-Dheadless=$headless")
[[ -z "$tag" ]] || command+=("-Dcucumber.filter.tags=$tag")
[[ -z "$base_url" ]] || command+=("-DbaseUrl=$base_url")

printf 'Running:'
printf ' %q' "${command[@]}"
printf '\n'
exec "${command[@]}"
