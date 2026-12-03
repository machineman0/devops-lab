#!/bin/bash
FAILED=0

for URL in $(cat scripts/urls.txt); do
  ./scripts/healthcheck.sh "$URL" || FAILED=$((FAILED + 1))
done

echo "Toplam hata: $FAILED"
[ $FAILED -eq 0 ] || exit 1
