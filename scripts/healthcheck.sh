#!/bin/bash
URL=$1

CODE=$(curl -s -o /dev/null -w "%{http_code}" "$URL")

if [ "$CODE" = "200" ] ; then
  echo "✅ $URL OK ($CODE)"
else
  echo "❌ $URL FAIL ($CODE)"
  exit 1
fi

