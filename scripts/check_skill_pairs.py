#!/usr/bin/env python3
"""Check that every skill has its Portuguese/English pair (spec 05-067 of lalgarve/jogo-acoes).

Red-phase stub: reads the arguments and checks nothing yet.
"""
import argparse
import sys


def main(argv=None):
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("--root", default=".", help="repository root")
    parser.add_argument("--base", help="base ref; commits in base..HEAD are checked for one-side changes")
    parser.parse_args(argv)
    return 0


if __name__ == "__main__":
    sys.exit(main())
