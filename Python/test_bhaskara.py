import unittest

from bhaskara import bhaskara


class TestBhaskara(unittest.TestCase):

    def test_two_real_roots(self):
        roots = bhaskara(1, -3, 2)
        self.assertCountEqual(roots, [2.0, 1.0])

    def test_no_real_roots(self):
        roots = bhaskara(1, 0, 1)
        self.assertEqual(roots, [])


if __name__ == "__main__":
    unittest.main()
